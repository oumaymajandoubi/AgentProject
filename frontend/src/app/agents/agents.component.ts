import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatTableModule } from '@angular/material/table';
import { MatBadgeModule } from '@angular/material/badge';
import { HttpClientModule } from '@angular/common/http';
import { Agent, AgentService } from '../services/agent.service';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'app-agents',
  standalone: true,
  imports: [CommonModule, MatTableModule, MatBadgeModule, HttpClientModule, MatProgressSpinnerModule,MatIconModule],
  templateUrl: './agents.component.html',
  styleUrls: ['./agents.component.css']
})
export class AgentsComponent implements OnInit {

  agents: Agent[] = [];
  displayedColumns = ['userId', 'fullName', 'email', 'emailVerified', 'roles', 'status', 'dateOfBirth', 'lastLogin'];
  loading = true;

  constructor(private agentService: AgentService) { }

  ngOnInit() {
    this.agentService.getAgents().subscribe({
      next: (data) => {
        this.agents = data;
        this.loading = false;
      },
      error: (err) => {
        console.error('Error fetching agents', err);
        this.loading = false;
      }
    });
  }
}
