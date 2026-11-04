"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and implements the core game logic including collision handling
and score management.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, updates game entities, handles
    collisions, and determines game outcomes.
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
        self._create_bricks()
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state flags
        self.running = False
        self.win = False
        self.loss = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        padding = 5
        offset_x = 50
        offset_y = 50
        
        # Create 8 rows of bricks
        for row in range(8):
            for col in range(10):
                x = offset_x + col * (brick_width + padding)
                y = offset_y + row * (brick_height + padding)
                
                # Alternate brick colors for visual appeal
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255),   # Blue
                    (75, 0, 130),  # Indigo
                    (238, 130, 238), # Violet
                    (255, 192, 203)  # Pink
                ]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, starts the game loop, and handles
        the game lifecycle until the game ends.
        """
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        self.win = False
        self.loss = False
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state only if not won or lost
            if not self.win and not self.loss:
                # Update ball position
                self.ball.move()
                
                # Handle wall collisions
                handle_wall_collisions(
                    self.ball,
                    self.screen_width,
                    self.screen_height
                )
                
                # Handle ball-paddle collision
                if check_collision(self.ball, self.paddle):
                    handle_ball_paddle_collision(self.ball, self.paddle)
                
                # Handle ball-brick collisions
                for brick in self.bricks:
                    if not brick.destroyed and check_collision(self.ball, brick):
                        handle_ball_brick_collision(self.ball, brick)
                        self.score.increment_bricks_destroyed()
                        self.score.update()
                        
                        # Check for win condition
                        if self.score.is_win():
                            self.win = True
                            break
                
                # Check for loss condition (ball goes below paddle)
                if self.ball.rect.bottom >= self.screen_height:
                    self.loss = True
            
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
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw win/lose message
            if self.win:
                win_text = font.render("You Win!", True, (0, 255, 0))
                screen.blit(win_text, (self.screen_width//2 - 50, self.screen_height//2))
            elif self.loss:
                lose_text = font.render("Game Over!", True, (255, 0, 0))
                screen.blit(lose_text, (self.screen_width//2 - 80, self.screen_height//2))
            
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
        
        pygame.quit()