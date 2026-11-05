"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state management.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_paddle_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision
)
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and state management."""

    def __init__(self, window_width: int = 800, window_height: int = 600) -> None:
        """
        Initialize the game with default window dimensions and entities.

        Args:
            window_width: Width of the game window (default: 800)
            window_height: Height of the game window (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Setup window
        self.window_width = window_width
        self.window_height = window_height
        self.screen = pygame.display.set_mode((window_width, window_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(window_width // 2, window_height // 2)
        self.paddle = Paddle(window_width // 2, window_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the start of the game."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updates game state,
        renders the game screen, and manages game flow.
        """
        self.running = True
        
        while self.running:
            # Process events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit Pygame
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Check collisions
        self._handle_collisions()
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win/lose conditions
        if self.score.is_win(self.bricks):
            print("Congratulations! You won!")
            self.running = False
        elif self._is_ball_lost():
            print("Game Over! You lost.")
            self.running = False

    def _handle_collisions(self) -> None:
        """
        Handle all collision cases in the game.
        
        Checks for ball-brick and ball-paddle collisions,
        and processes appropriate responses.
        """
        # Check ball-brick collisions
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process one collision per frame
        
        # Check ball-paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.window_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')

    def _is_ball_lost(self) -> bool:
        """
        Check if the ball has gone below the paddle (player loses).
        
        Returns:
            True if the ball is below the paddle, False otherwise
        """
        return self.ball.rect.bottom > self.window_height

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        Clears the screen and draws all visible game entities.
        """
        # Clear screen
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
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()