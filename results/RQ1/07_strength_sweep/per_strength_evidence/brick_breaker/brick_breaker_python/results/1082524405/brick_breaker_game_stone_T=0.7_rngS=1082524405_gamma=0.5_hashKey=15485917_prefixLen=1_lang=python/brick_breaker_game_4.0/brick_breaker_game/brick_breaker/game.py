"""
Game orchestration for the brick breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, and handling of game events.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.running = False
        
        # Initialize pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self._should_exit_flag = False

    def _create_bricks(self) -> None:
        """Create the brick layout."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + 50
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Ball and paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball and brick collisions
        bricks_destroyed = 0
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                bricks_destroyed += 1
        
        # Update score if any bricks were destroyed
        if bricks_destroyed > 0:
            self.score.update(bricks_destroyed)

    def _check_win_condition(self) -> bool:
        """Check if the player has won the game."""
        return self.score.is_win()

    def _check_loss_condition(self) -> bool:
        """Check if the player has lost the game."""
        return self.score.is_game_over()

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._should_exit_flag = True

    def _update(self) -> None:
        """Update game state."""
        # Move ball
        self.ball.move()
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Handle collisions
        self._handle_collisions()
        
        # Check win/lose conditions
        if self._check_win_condition():
            self.running = False
        elif self._check_loss_condition():
            self.running = False

    def _draw(self) -> None:
        """Draw all game elements."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (self.ball.rect.centerx, self.ball.rect.centery), 
                          self.ball.radius)
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def _should_exit(self) -> bool:
        """Check if the game should exit."""
        return self._should_exit_flag

    def run(self) -> None:
        """
        Run the main game loop.
        
        The game loop handles events, updates game state, and renders the display.
        """
        self.running = True
        
        while not self._should_exit() and self.running:
            # Handle events
            self._handle_events()
            
            # Get keyboard input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game state
            self._update()
            
            # Render everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Quit pygame
        pygame.quit()