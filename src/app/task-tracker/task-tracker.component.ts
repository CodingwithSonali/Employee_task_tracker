import { Component } from '@angular/core';

interface Task {
  employeeName: string;
  taskTitle: string;
  priority: string;
  dueDate: string;
}

@Component({
  selector: 'app-task-tracker',
  templateUrl: './task-tracker.component.html',
  styleUrls: ['./task-tracker.component.css']
})
export class TaskTrackerComponent {
  employeeName: string = '';
  taskTitle: string = '';
  priority: string = 'Low';
  dueDate: string = '';

  tasks: Task[] = [];

  addTask() {
    if (this.employeeName && this.taskTitle && this.priority && this.dueDate) {
      this.tasks.push({
        employeeName: this.employeeName,
        taskTitle: this.taskTitle,
        priority: this.priority,
        dueDate: this.dueDate
      });
      this.employeeName = '';
      this.taskTitle = '';
      this.priority = 'Low';
      this.dueDate = '';
    } else {
      alert("All fields are required.");
    }
  }

  getPriorityStyle(priority: string) {
    return {
      'color': priority === 'High' ? 'red' : priority === 'Medium' ? 'orange' : 'green',
      'font-weight': priority === 'High' ? 'bold' : 'normal'
    };
  }
}

