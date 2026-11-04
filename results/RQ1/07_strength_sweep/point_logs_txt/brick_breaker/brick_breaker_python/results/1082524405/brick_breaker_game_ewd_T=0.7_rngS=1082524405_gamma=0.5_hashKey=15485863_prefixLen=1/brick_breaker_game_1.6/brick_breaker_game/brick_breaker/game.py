"""
Game orchestration module for the brick breaker game.

This module coordinates the game lifecycle, managing the main game loop
and orchestrating interactions between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker game.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score tracking. It also controls the main game loop and handles
    game events.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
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
        
        self.score = Score()
        
        # Game state
        self.running = False
        self.balls_remaining = 3
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state, and renders
        the game until the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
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
                
            # Keep paddle within screen bounds
            self.paddle.constrain_to_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle wall collisions
            if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.rect.top <= 0:
                self.ball.bounce('vertical')
                
            # Handle paddle collision
            if check_collision(self.ball.rect, self.paddle.rect):
                bounce_direction = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
                self.ball.bounce(bounce_direction)
                
            # Handle brick collisions
            for brick in self.bricks[:]:  # Create a copy to safely modify during iteration
                if not brick.is_destroyed() and check_collision(self.ball.rect, brick.rect):
                    bounce_direction = handle_ball_brick_collision(self.ball.rect, brick.rect)
                    self.ball.bounce(bounce_direction)
                    brick.destroy()
                    self.score.update()
                    
            # Check if ball is out of bounds (lost a life)
            if self.ball.rect.top > self.screen_height:
                self.balls_remaining -= 1
                if self.balls_remaining > 0:
                    # Reset ball position
                    self.ball = Ball(
                        x=self.screen_width // 2,
                        y=self.screen_height // 2
                    )
                else:
                    # Game over
                    self.running = False
                    
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), 
                             (int(self.ball.rect.centerx), int(self.ball.rect.centery)), 
                             self.ball.radius)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(screen, brick.color, brick.rect)
                    
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw balls remaining
            balls_text = font.render(f"Balls: {self.balls_remaining}", True, (255, 255, 255))
            screen.blit(balls_text, (10, 50))
            
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
            
        pygame.quit()