"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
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
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, initializes all game objects,
    and handles the coordination between different game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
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
        
        # Game objects
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle: Paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        self.bricks: List[Brick] = []
        self._initialize_bricks()
        
        self.score: Score = Score()
        
        # Game state
        self.running: bool = True
        self.clock: pygame.time.Clock = pygame.time.Clock()

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Update score with total bricks
        self.score.update(0, len(self.bricks))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state,
        and renders the game screen until the game ends.
        """
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)

    def _handle_events(self) -> None:
        """Process user input and system events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            
            # Handle key presses for paddle movement
            if event.type == pygame.KEYDOWN:
                if event.key == pygame.K_LEFT:
                    self.paddle.move(-1)
                elif event.key == pygame.K_RIGHT:
                    self.paddle.move(1)
                elif event.key == pygame.K_r and (self.score.is_game_over() or self.score.is_win()):
                    # Reset game if space is pressed and game is over
                    self._reset_game()

    def _update(self) -> None:
        """Update game state including positions and collisions."""
        # Move the ball
        self.ball.move()
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Handle collisions
        self._handle_collisions()
        
        # Handle wall collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Check win condition
        if self.score.is_win():
            # Reset bricks for next round (or show win message)
            self._reset_game()
        
        # Check lose condition
        if self.score.is_game_over():
            # Reset game for next attempt
            self._reset_game()

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball-Paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball-Brick collisions
        bricks_destroyed = 0
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                bricks_destroyed += 1
        
        # Update score with newly destroyed bricks
        if bricks_destroyed > 0:
            self.score.update(bricks_destroyed, len(self.bricks))

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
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
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def _reset_game(self) -> None:
        """Reset the game to initial state."""
        # Reset ball position and velocity
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Reset paddle position
        self.paddle = Paddle(
            x=self.screen_width // 2 - 50,
            y=self.screen_height - 50
        )
        
        # Reinitialize bricks
        self._initialize_bricks()
        
        # Reset score
        self.score.reset()