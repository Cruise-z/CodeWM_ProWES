"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score tracking.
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
    """Main game class that orchestrates the brick breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball()
        self.paddle = Paddle()
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self._running = False
        
    def _initialize_bricks(self) -> None:
        """Create and position the bricks in the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Set maximum points based on number of bricks
        total_bricks = len(self.bricks)
        self.score.set_max_points(total_bricks * 10)
    
    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False
    
    def _update(self) -> None:
        """Update game state."""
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
            self.ball.bounce(horizontal=True)
        if collisions['top']:
            self.ball.bounce(vertical=True)
        # Note: Bottom collision is handled elsewhere (e.g., game over condition)
        
        # Check paddle collision
        if ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
        
        # Check brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if brick.is_active and ball_brick_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                break  # Only one collision per frame
    
    def _draw(self, screen: pygame.Surface) -> None:
        """Draw all game elements."""
        # Clear screen
        screen.fill((0, 0, 0))  # Black background
        
        # Draw ball
        pygame.draw.circle(
            screen, 
            (255, 255, 255),  # White color
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen, 
            (0, 255, 0),  # Green color
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.is_active:
                pygame.draw.rect(
                    screen, 
                    (255, 0, 0),  # Red color
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw win/lose messages
        if self.score.is_win(len([b for b in self.bricks if not b.is_active]), len(self.bricks)):
            win_text = font.render("You Win!", True, (0, 255, 0))
            screen.blit(win_text, (self.screen_width // 2 - 50, self.screen_height // 2))
        elif self.ball.rect.bottom >= self.screen_height:
            lose_text = font.render("Game Over", True, (255, 0, 0))
            screen.blit(lose_text, (self.screen_width // 2 - 70, self.screen_height // 2))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, runs the game loop until the user quits,
        and handles cleanup.
        """
        pygame.init()
        
        # Setup display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self._running = True
        
        while self._running:
            self._handle_events()
            self._update()
            
            # Draw everything
            self._draw(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()