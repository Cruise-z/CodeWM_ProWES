"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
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
    
    This class handles the game loop, initializes game objects,
    processes user input, and manages game state transitions.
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
        
        # Initialize game objects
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
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles events, updates game state,
        and renders the game screen until the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle keyboard input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
                
            # Keep paddle within screen bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Check for wall collisions
            wall_collisions = wall_collision(
                self.ball.rect,
                self.screen_width,
                self.screen_height
            )
            
            # Handle wall bounces
            if wall_collisions['left'] or wall_collisions['right']:
                self.ball.bounce('horizontal')
            if wall_collisions['top']:
                self.ball.bounce('vertical')
            if wall_collisions['bottom']:
                # Game over condition - ball fell below screen
                running = False
                
            # Check for paddle collision
            if ball_paddle_collision(self.ball.rect, self.paddle.rect):
                self.ball.bounce('vertical')
                
            # Check for brick collisions
            for brick in self.bricks:
                if not brick.destroyed and ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    break  # Only handle one collision per frame
                    
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(self.bricks):
                running = False
                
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
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()