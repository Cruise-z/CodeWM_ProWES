"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the main game loop
and coordinating interactions between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 100
        brick_height = 20
        brick_padding = 5
        bricks_per_row = self.screen_width // (brick_width + brick_padding)
        
        # Create multiple rows of bricks
        for row in range(5):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update all game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle ball collisions
        # Wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Paddle collision
        horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
            self.ball.rect, self.paddle.rect
        )
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.alive:
                continue
                
            horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                self.ball.rect, brick.rect
            )
            if horizontal_bounce or vertical_bounce:
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                bricks_to_destroy.append(brick)
                self.score.update(10)
        
        # Destroy hit bricks
        for brick in bricks_to_destroy:
            brick.destroy()
        
        # Check if ball is out of bounds (lose condition)
        if self.ball.y > self.screen_height:
            self.running = False
        
        # Check if all bricks are destroyed (win condition)
        if all(not brick.alive for brick in self.bricks):
            self.running = False

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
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
            (255, 255, 255), 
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
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(
            self.score.get_formatted_score(), 
            True, 
            (255, 255, 255)
        )
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game lifecycle including event processing,
        updating game state, rendering, and controlling frame rate.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update_game_state()
            self._render()
            self.clock.tick(60)  # 60 FPS
            
        # Clean up
        pygame.quit()