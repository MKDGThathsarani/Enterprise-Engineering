import { Component, OnInit, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { initFlowbite } from 'flowbite/lib/esm/components';
import { Nav } from './component/nav/nav'; // ← නිවැරදි path එක

@Component({
  imports: [RouterOutlet, Nav], // ← class එකේ නම Nav
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App implements OnInit {
  protected readonly title = signal('CutomBackend');

  ngOnInit(): void {
    initFlowbite();
  }
}