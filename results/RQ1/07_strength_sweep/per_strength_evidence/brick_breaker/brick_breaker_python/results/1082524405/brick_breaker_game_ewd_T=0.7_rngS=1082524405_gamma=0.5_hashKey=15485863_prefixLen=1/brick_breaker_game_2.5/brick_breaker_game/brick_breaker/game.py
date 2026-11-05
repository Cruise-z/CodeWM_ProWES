"""
Game orchestration module for the brick breaker game.

This module coordinates the game lifecycle, managing the main game loop,
handling events, updating game state, and rendering the game elements.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    check_collision,
    ball_paddle_collision,
    ball_brick_collision,
    wall_collision
)
from brick_breaker.score import Score


class Game:
    """Main game class that orchestrates the brick breaker game."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height - 50)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update(self) -> None:
        """Update game state."""
        # Move the paddle
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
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
            self.ball.bounce(horizontal=True)
        if collisions['top']:
            self.ball.bounce(vertical=True)
        if collisions['bottom']:
            # Reset ball position if it goes below screen
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height - 50
            self.ball.speed_x = 4.0
            self.ball.speed_y = -4.0
        
        # Check paddle collision
        if ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and ball_brick_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.ball.bounce(vertical=True)
                break  # Only process one collision per frame
                
        # Update score
        self.score.update(self.bricks)

    def render(self) -> None:
        """Render all game elements."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.rect.center,
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """Main game loop."""
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            
            # Cap the frame rate
            self.clock.tick(60)
            
        pygame.quit()