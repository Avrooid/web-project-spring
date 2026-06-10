import { CommonModule } from '@angular/common';
import { Component, OnDestroy, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';

interface HeroSlide {
  title: string;
  description: string;
  image: string;
}

@Component({
  selector: 'app-home-page',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './home-page.component.html',
  styleUrls: ['./home-page.component.css']
})
export class HomePageComponent implements OnInit, OnDestroy {
  readonly slides: HeroSlide[] = [
    {
      title: 'Портреты с мягким светом',
      description: 'Собираем образ, свет и настроение в одном кадре без лишней суеты.',
      image: 'https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?auto=format&fit=crop&w=1200&q=80'
    },
    {
      title: 'Семейные истории в интерьере',
      description: 'Делаем живые кадры, в которых комфортно и взрослым, и детям.',
      image: 'https://images.unsplash.com/photo-1519741497674-611481863552?auto=format&fit=crop&w=1200&q=80'
    },
    {
      title: 'Рекламные кадры для брендов',
      description: 'Помогаем получить чистый визуал для каталога, соцсетей и промо.',
      image: 'https://images.unsplash.com/photo-1524504388940-b1c1722653e1?auto=format&fit=crop&w=1200&q=80'
    }
  ];

  readonly advantages = [
    'Интерьерная студия с несколькими световыми сценами',
    'Быстрое онлайн-бронирование без звонков',
    'Ретушь и отбор лучших кадров после съемки'
  ];

  activeSlide = 0;
  private intervalId?: number;

  ngOnInit(): void {
    this.intervalId = window.setInterval(() => this.nextSlide(), 5000);
  }

  ngOnDestroy(): void {
    if (this.intervalId) {
      window.clearInterval(this.intervalId);
    }
  }

  setSlide(index: number): void {
    this.activeSlide = index;
  }

  nextSlide(): void {
    this.activeSlide = (this.activeSlide + 1) % this.slides.length;
  }

  prevSlide(): void {
    this.activeSlide = (this.activeSlide - 1 + this.slides.length) % this.slides.length;
  }
}
