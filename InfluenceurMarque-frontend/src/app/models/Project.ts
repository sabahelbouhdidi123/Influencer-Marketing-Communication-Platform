import { Contract } from "./contract";
import { Partner } from "./partner";

export interface Project {
    id?: number;
    name: string;
    description: string;
    created_at?: number[];
    partnerDto: Partner;
    contractsDto?: Contract[];
}
