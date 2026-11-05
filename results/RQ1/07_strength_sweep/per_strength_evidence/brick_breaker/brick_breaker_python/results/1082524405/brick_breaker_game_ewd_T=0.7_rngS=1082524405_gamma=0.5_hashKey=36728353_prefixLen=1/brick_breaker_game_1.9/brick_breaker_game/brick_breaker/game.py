"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle and interactions."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Game settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score: Score = Score()
        self.lives: int = 3
        self.running: bool = True
        
        # Game states
        self.game_over: bool = False
        self.win: bool = False

    def run(self) -> None:
        """
        Run the main game loop.

        This method controls the flow of the game, handling events,
        updating game state, and rendering the screen.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle wall collisions
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce('vertical')
            
            # Handle ball-paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Handle ball-brick collisions
            bricks_to_remove = []
            for brick in self.bricks:
                if brick.alive and check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    self.score.update(10)
                    bricks_to_remove.append(brick)
            
            # Remove destroyed bricks
            for brick in bricks_to_remove:
                self.bricks.remove(brick)
            
            # Check win condition
            if len([b for b in self.bricks if b.alive]) == 0:
                self.win = True
                self.game_over = True
            
            # Check if ball is out of bounds (lose a life)
            if self.ball.y > self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.game_over = True
                else:
                    # Reset ball position
                    self.ball.x = self.screen_width // 2
                    self.ball.y = self.screen_height // 2
                    self.ball.speed_x = 5.0
                    self.ball.speed_y = -5.0
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen, 
                (0, 255, 0), 
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if brick.alive:
                    pygame.draw.rect(
                        self.screen, 
                        (255, 0, 0), 
                        brick.rect
                    )
            
            # Draw score and lives
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            self.screen.blit(lives_text, (10, 50))
            
            # Display win/lose message
            if self.game_over:
                if self.win:
                    message = "You Win!"
                else:
                    message = "Game Over"
                
                win_font = pygame.font.Font(None, 72)
                win_text = win_font.render(message, True, (255, 255, 255))
                text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
                self.screen.blit(win_text, text_rect)
            
            pygame.display.flip()
            self.clock.tick(60)  # 60 FPS
        
        pygame.quit()