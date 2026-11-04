"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score components to create a complete gameplay experience.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .score import Score
from .collision import (
    ball_paddle_collision,
    ball_brick_collision,
    wall_collision
)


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
        
        # Setup bricks
        self._setup_bricks()
        
        # Game state
        self._running = False
        self._clock = pygame.time.Clock()
        
        # Set maximum points for winning
        self.score.set_max_points(len(self.bricks) * 10)

    def _setup_bricks(self) -> None:
        """Create and position the bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_events(self) -> None:
        """Handle pygame events such as quitting the game."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False

    def _update(self) -> None:
        """
        Update game state including ball movement, collisions, and scoring.
        
        Handles ball physics, collision detection, and game state changes.
        """
        if not self._running:
            return
            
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
        if collisions['bottom']:
            # Reset ball position if it goes below the paddle
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
        
        # Check paddle collision
        if ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
            # Add some angle variation based on where the ball hits the paddle
            paddle_center = self.paddle.x + self.paddle.width / 2
            ball_center = self.ball.x
            diff = (ball_center - paddle_center) / (self.paddle.width / 2)
            
            # Adjust the bounce angle
            self.ball.speed_x = diff * 5.0
        
        # Check brick collisions
        for brick in self.bricks[:]:  # Use slice copy to allow modification during iteration
            if brick.is_active and ball_brick_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                
                # Remove destroyed brick from the list
                self.bricks.remove(brick)

    def _draw(self, screen: pygame.Surface) -> None:
        """
        Draw all game elements to the screen.

        Args:
            screen: Pygame surface to draw on
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            screen, 
            (0, 255, 0), 
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.is_active:
                pygame.draw.rect(
                    screen, 
                    (255, 0, 0), 
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw win/lose messages
        if self.score.is_winner():
            win_text = font.render("You Win!", True, (255, 255, 0))
            screen.blit(win_text, (self.screen_width // 2 - 50, self.screen_height // 2))
        elif self.score.is_loser():
            lose_text = font.render("Game Over!", True, (255, 0, 0))
            screen.blit(lose_text, (self.screen_width // 2 - 70, self.screen_height // 2))

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, runs the game loop until the user quits,
        and handles cleanup.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self._running = True
        
        while self._running:
            self._handle_events()
            self._update()
            self._draw(screen)
            
            # Cap the frame rate
            self._clock.tick(60)
            
            # Update the display
            pygame.display.flip()
        
        pygame.quit()