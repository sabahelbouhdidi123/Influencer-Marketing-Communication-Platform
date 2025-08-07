export interface Partner {
    id?: number;
  email: string;
  description: string;
  password: string;
  profilePicture?: string;
  name: string;
  country: string;
  city: string;
  created_at?: Date;
  userType?: string;

  sentMessagesDto?: any[];
  receivedMessagesDto?: any[];
  contractsDto?: any[];
  projectsDto?: any[];

}
