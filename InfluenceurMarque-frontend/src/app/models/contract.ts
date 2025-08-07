export interface Contract {
    id?: number;
    projectId:number;
    influencerId:number;
    partnerId:number
    termsAndConditions:string; 
    status:string;
    created_at?:  number[];
}