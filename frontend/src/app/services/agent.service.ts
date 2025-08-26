import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Role {
  name: string;
}

export interface UserInfo {
  status: string;
  deleteDate: string | null;
  adminUser: boolean;
  emailPecVerified: boolean;
  temporalPassword: boolean;
}

export interface UserAddress {
  country: string;
  state: string;
  addressLine: string;
  zipCode: string;
}

export interface Agent {
  userId: string;
  fullName: string;
  email: string;
  emailPec: string;
  roles: Role[];
  active: boolean;
  dateOfBirth: string;
  lastLogin: string;
  userInfo: UserInfo;
  userAddress: UserAddress;
}

@Injectable({
  providedIn: 'root'
})
export class AgentService {

  private apiUrl = 'http://localhost:8080/api/v1/agents';

  constructor(private http: HttpClient) { }

  getAgents(): Observable<Agent[]> {
    return this.http.get<Agent[]>(this.apiUrl);
  }
}
