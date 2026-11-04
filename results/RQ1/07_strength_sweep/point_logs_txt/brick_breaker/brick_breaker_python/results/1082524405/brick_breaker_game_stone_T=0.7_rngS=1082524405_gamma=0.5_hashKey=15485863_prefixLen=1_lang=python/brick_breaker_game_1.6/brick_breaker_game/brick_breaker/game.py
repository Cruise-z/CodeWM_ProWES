"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating all game entities
and handling game states such as running, winning, and losing.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    ball_paddle_collision,
    ball_brick_collision,
    wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Game entities
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle: Paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Game state
        self.score: Score = Score()
        self.lives: int = 3
        self.running: bool = True
        self.win: bool = False
        self.loss: bool = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles events, updates game state,
        and renders the game until the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        pygame.display.set_caption("Brick Breaker")
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
                
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Check wall collisions
            collisions = wall_collision(
                self.ball.rect,
                self.screen_width,
                self.screen_height
            )
            
            # Handle wall bounces
            if collisions['left'] or collisions['right']:
                self.ball.bounce('horizontal')
            if collisions['top']:
                self.ball.bounce('vertical')
            if collisions['bottom']:
                # Lose a life when ball hits bottom
                self.lives -= 1
                if self.lives <= 0:
                    self.loss = True
                    self.running = False
                else:
                    # Reset ball position
                    self.ball.rect.x = self.screen_width // 2
                    self.ball.rect.y = self.screen_height // 2
                    self.ball.speed_x = 5.0
                    self.ball.speed_y = -5.0
            
            # Check paddle collision
            if ball_paddle_collision(self.ball.rect, self.paddle.rect):
                self.ball.bounce('vertical')
            
            # Check brick collisions
            for brick in self.bricks:
                if not brick.destroyed and ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    break  # Only handle one collision per frame for simplicity
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(self.bricks):
                self.win = True
                self.running = False
                
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen,
                (255, 255, 255),
                (self.ball.rect.centerx, self.ball.rect.centery),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                (255, 255, 255),
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score and lives
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            screen.blit(lives_text, (10, 50))
            
            # Draw win/loss messages
            if self.win:
                win_text = font.render("You Win!", True, (0, 255, 0))
                screen.blit(win_text, (self.screen_width // 2 - 50, self.screen_height // 2))
            elif self.loss:
                loss_text = font.render("Game Over!", True, (255, 0, 0))
                screen.blit(loss_text, (self.screen_width // 2 - 70, self.screen_height // 2))
            
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
            
        pygame.quit()