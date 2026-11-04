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
    check_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Main game class that orchestrates the game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Game settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Game entities
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle: Paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score: Score = Score()
        self.running: bool = False
        
    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        # Create a grid of bricks
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y)
                self.bricks.append(brick)
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state,
        and renders the game until the game ends.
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
            
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()
    
    def _update(self) -> None:
        """Update all game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collisions(
            self.ball,
            self.screen_width,
            self.screen_height
        )
        
        # Move the paddle (simple AI - follows the ball)
        if self.ball.rect.centerx < self.paddle.rect.centerx:
            self.paddle.move('left')
        elif self.ball.rect.centerx > self.paddle.rect.centerx:
            self.paddle.move('right')
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Check collisions
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only collide with one brick at a time
        
        # Update score
        self.score.update(self.bricks)
    
    def _render(self, screen) -> None:
        """Render all game entities to the screen."""
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            self.ball.rect.center,
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
    
    def _is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over (win or lose), False otherwise
        """
        # Check win condition
        if self.score.is_win(self.bricks):
            return True
        
        # Check lose condition
        if self.score.is_loss(self.ball.rect.y, self.screen_height):
            return True
        
        return False