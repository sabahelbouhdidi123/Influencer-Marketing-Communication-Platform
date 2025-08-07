import { CommonModule } from '@angular/common';
import { Component, Input, OnInit, OnChanges, SimpleChanges } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { forkJoin } from 'rxjs';
import { MessageService } from '../services/message.service';
import { LoginService } from '../services/login.service';
import { UserProfileService } from '../services/user-profile.service';
import { Message } from '../models/message';

@Component({
  selector: 'app-messages',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './messages.component.html',
  styleUrl: './messages.component.css'
})
export class MessagesComponent implements OnInit, OnChanges {

  @Input() initialRecipient: any;

  user: any;
  token: any;
  loading = true;

  messages: (Message & { otherUser?: any })[] = [];
  conversations: any[] = [];
  selectedConversation: any = null;

  newMessage: string = '';
  searchTerm: string = '';

  pendingInitialRecipient: any = null;

  constructor(
    private loginService: LoginService,
    private userProfileService: UserProfileService,
    private messageService: MessageService
  ) {}

  ngOnInit(): void {
    this.token = this.loginService.getToken();

    this.loginService.getCurrentUser(this.token).subscribe({
      next: (userData) => {
        this.user = userData;
        this.loadMessages();
        this.startAutoRefresh();

        if (this.initialRecipient) {
          this.pendingInitialRecipient = this.initialRecipient;
        }
      },
      error: (err) => {
        this.loading = false;
      }
    });
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['initialRecipient'] && this.initialRecipient && this.user) {
      this.pendingInitialRecipient = this.initialRecipient;
    }
  }

  startAutoRefresh() {
    const refresh = () => {
      this.loadMessages();
      this.checkUnreadInSelectedConversation();
      setTimeout(refresh, 2000);
    };
    refresh();
  }

  loadMessages() {
    if (!this.user) return;

    this.messageService.getMessagesForUser(this.user.id, this.token).subscribe({
      next: (data) => {
        if (data.length === 0) {
          this.loading = false;
          if (this.pendingInitialRecipient) {
            const fakeCvr = {
              otherUser: this.pendingInitialRecipient,
              text: '',
              sentAt: new Date(),
              status: 'READ',
              senderId: this.user.id,
              recipientId: this.pendingInitialRecipient.id
            };
            this.conversations.push(fakeCvr);
            this.selectConversation(fakeCvr);
            this.pendingInitialRecipient = null;
          }
          return;
        }

        data.forEach(msg => {
          if (Array.isArray(msg.sentAt)) {
            msg.sentAt = new Date(
              msg.sentAt[0], msg.sentAt[1] - 1, msg.sentAt[2],
              msg.sentAt[3], msg.sentAt[4], msg.sentAt[5]
            );
          } else {
            msg.sentAt = new Date(msg.sentAt);
          }
        });



        const profileObservables = data.map(msg => {
          const otherUserId = (msg.senderId === this.user.id) ? msg.recipientId : msg.senderId;
          return this.userProfileService.getUserProfileById(otherUserId, this.token);
        });
       
        
        forkJoin(profileObservables).subscribe({
          next: (profiles) => {
            data.forEach((msg, index) => {
              (msg as any).otherUser = profiles[index];
              this.updateConversations(msg);
            });

            const newMessages = data.filter(
              newMsg => !this.messages.some(
                oldMsg =>
                  oldMsg.text === newMsg.text &&
                  new Date(oldMsg.sentAt).getTime() === new Date(newMsg.sentAt).getTime()
              )
            );
            if (newMessages.length > 0) {
              sentAt: new Date()

              this.messages = [...this.messages, ...newMessages];
              this.messages.sort((a, b) => new Date(a.sentAt).getTime() - new Date(b.sentAt).getTime());

              setTimeout(() => {
                const chat = document.querySelector('.chat-messages');
                if (chat) chat.scrollTop = chat.scrollHeight;
              }, 100);
            }

            this.loading = false;

            if (this.pendingInitialRecipient) {
              const existing = this.conversations.find(
                c => c.otherUser?.id === this.pendingInitialRecipient.id
              );

              if (existing) {
                this.selectConversation(existing);
              } else {
                const fakeCvr = {
                  otherUser: this.pendingInitialRecipient,
                  text: '',
                  sentAt: new Date(),
                  status: 'READ',
                  senderId: this.user.id,
                  recipientId: this.pendingInitialRecipient.id
                };
                this.conversations.push(fakeCvr);
                this.selectConversation(fakeCvr);
              }

              this.pendingInitialRecipient = null;
            }
          },
          error: (err) => {
            this.loading = false;
          }
        }
      );
      },
      error: (err) => {
        this.loading = false;
      }
    });
  }

  updateConversations(msg: any) {
    const otherUserId = msg.otherUser?.id;
    const existingIndex = this.conversations.findIndex(
      c => c.otherUser?.id === otherUserId
    );

    if (existingIndex >= 0) {
      if (new Date(msg.sentAt) > new Date(this.conversations[existingIndex].sentAt)) {
        this.conversations[existingIndex] = msg;
      }
    } else {
      this.conversations.push(msg);
    }

    this.conversations.sort((a, b) => new Date(b.sentAt).getTime() - new Date(a.sentAt).getTime());
  }

  selectConversation(msg: any) {
    this.selectedConversation = msg;

    const unreadMessages = this.filteredMessages.filter(
      m => m.recipientId === this.user.id && m.status === 'UNREAD'
    );

    if (unreadMessages.length > 0) {
      this.updateMessages(unreadMessages);
    }

    setTimeout(() => {
      const chat = document.querySelector('.chat-messages');
      if (chat) chat.scrollTop = chat.scrollHeight;
    }, 100);
  }

  sendMessage() {
    if (!this.newMessage.trim() || !this.selectedConversation) return;

    const messageToSend: Message = {
      senderId: this.user.id,
      recipientId: this.selectedConversation.otherUser.id,
      text: this.newMessage,
      sentAt: new Date(),
      status: 'UNREAD'
    };

    this.newMessage = '';

    this.messageService.addMessage(messageToSend, this.token).subscribe({
      next: () => {},
      error: (err) => {
        console.error('Erreur envoi message', err);
      }
    });
  }

  get filteredMessages(): Message[] {
    if (!this.selectedConversation) return [];
    return this.messages
      .filter(m =>
        (m.senderId === this.user.id && m.recipientId === this.selectedConversation.otherUser.id) ||
        (m.senderId === this.selectedConversation.otherUser.id && m.recipientId === this.user.id)
      )
      .sort((a, b) => new Date(a.sentAt).getTime() - new Date(b.sentAt).getTime());
  }

  updateMessages(messages: Message[]): void {
    messages.forEach((message) => {
      message.status = 'READ';
      this.messageService.updateMessage(message.id!, message, this.token).subscribe({
        next: () => console.log(`Message ${message.id} mis à jour`),
        error: (err) => console.error(`Erreur update message ${message.id}`, err)
      });
    });
  }

  get filteredConversations() {
    if (!this.searchTerm) return this.conversations;

    const lowerSearch = this.searchTerm.toLowerCase();
    return this.conversations.filter(cvr =>
      (cvr.otherUser?.name || 'User').toLowerCase().includes(lowerSearch) ||
      (cvr.text || '').toLowerCase().includes(lowerSearch)
    );
  }

  checkUnreadInSelectedConversation() {
    if (!this.selectedConversation) return;

    const unreadMessages = this.filteredMessages.filter(
      m => m.recipientId === this.user.id && m.status === 'UNREAD'
    );

    if (unreadMessages.length > 0) {
      this.updateMessages(unreadMessages);
    }
  }
}
