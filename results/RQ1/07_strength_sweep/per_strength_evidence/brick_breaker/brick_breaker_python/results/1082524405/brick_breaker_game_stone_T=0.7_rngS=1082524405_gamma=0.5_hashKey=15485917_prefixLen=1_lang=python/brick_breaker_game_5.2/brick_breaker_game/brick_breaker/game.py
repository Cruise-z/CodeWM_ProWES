"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game loop,
manages game entities, and handles game state transitions.
"""

import pygame
from typing import List, Optional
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
    """Main game class that orchestrates the brick breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        self._should_exit_flag = False
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks each
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and paddle collision
        horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(
            self.ball.rect, 
            self.paddle.rect
        )
        if horizontal_bounce or vertical_bounce:
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Ball and brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.destroyed:
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(
                    self.ball.rect, 
                    brick.rect
                )
                if horizontal_bounce or vertical_bounce:
                    self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                    bricks_to_destroy.append(brick)
        
        # Destroy collided bricks and update score
        for brick in bricks_to_destroy:
            brick.destroy()
            self.score.update(1)
        
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        self.score.check_win_condition(len(self.bricks), destroyed_bricks)

    def _check_loss_condition(self) -> None:
        """Check if the player has lost all lives."""
        if self.ball.rect.bottom > self.screen_height:
            self.score.lose_life()

    def _should_exit(self) -> bool:
        """Check if the game should exit."""
        return self._should_exit_flag or self.score.game_over or self.score.win

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, sets up the display, and runs the game loop
        until the game is over or the user exits.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        
        self.running = True
        while not self._should_exit():
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._should_exit_flag = True
            
            # Get keyboard input
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            
            # Update game state
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check loss condition
            self._check_loss_condition()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), 
                             (self.ball.rect.centerx, self.ball.rect.centery), 
                             self.ball.radius)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
            screen.blit(lives_text, (10, 50))
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()