"""
Game lifecycle orchestration for the brick breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game events and state transitions.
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
    
    This class manages the game loop, updates game objects, handles
    collisions, and tracks the game state including score and win/loss conditions.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Game configuration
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
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game loop
        until the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
                
            # Keep paddle within bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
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
                # Ball fell below screen - check loss condition
                if self.score.check_loss(self.ball.rect.y, self.screen_height):
                    self.running = False
                    
            # Check paddle collision
            if ball_paddle_collision(self.ball.rect, self.paddle.rect):
                self.ball.bounce('vertical')
                
            # Check brick collisions
            for brick in self.bricks:
                if not brick.destroyed and ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.ball.bounce('vertical')
                    break  # Only handle one collision per frame
                    
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.check_win(self.bricks):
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
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Cap the frame rate
            self.clock.tick(60)
            
        pygame.quit()