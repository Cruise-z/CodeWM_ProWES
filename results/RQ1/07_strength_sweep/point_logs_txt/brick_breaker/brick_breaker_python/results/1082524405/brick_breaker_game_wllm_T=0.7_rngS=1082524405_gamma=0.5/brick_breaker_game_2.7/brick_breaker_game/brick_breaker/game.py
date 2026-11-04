"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    ball_paddle_collision,
    ball_brick_collision,
    resolve_ball_paddle_collision,
    resolve_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the main game loop and game state management."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255), (75, 0, 130)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()
        self.running = False

    def _should_continue(self) -> bool:
        """
        Determine if the game should continue running.
        
        Returns:
            True if the game should continue, False otherwise
        """
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            return False
            
        # Check lose condition (ball falls below paddle)
        if self.ball.rect.y > self.screen_height:
            return False
            
        return True

    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
            
        self.paddle.move(direction)
        self.paddle.keep_in_bounds(self.screen_width)

    def _update_game_state(self) -> None:
        """Update the positions and states of game entities."""
        # Move the ball
        self.ball.move()
        
        # Check collisions
        # Ball with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball with paddle
        if ball_paddle_collision(self.ball, self.paddle):
            resolve_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball with bricks
        for brick in self.bricks:
            if ball_brick_collision(self.ball, brick):
                resolve_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                break  # Only handle one collision per frame
                
        # Keep ball in bounds (this can happen after bouncing off walls)
        if self.ball.rect.left < 0:
            self.ball.rect.left = 0
        if self.ball.rect.right > self.screen_width:
            self.ball.rect.right = self.screen_width
            
        # Keep ball above bottom
        if self.ball.rect.top < 0:
            self.ball.rect.top = 0

    def _draw(self, screen) -> None:
        """
        Draw all game entities on the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill background
        screen.fill((0, 0, 0))
        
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

    def run(self) -> None:
        """
        Run the main game loop.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running and self._should_continue():
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render
            self._draw(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()