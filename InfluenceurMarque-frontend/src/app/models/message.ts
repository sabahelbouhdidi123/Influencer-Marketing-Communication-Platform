export interface Message {
    id?: number;
    text: string;
    senderId:number;
    recipientId:number;
    status:string; 
    sentAt: Date;
}