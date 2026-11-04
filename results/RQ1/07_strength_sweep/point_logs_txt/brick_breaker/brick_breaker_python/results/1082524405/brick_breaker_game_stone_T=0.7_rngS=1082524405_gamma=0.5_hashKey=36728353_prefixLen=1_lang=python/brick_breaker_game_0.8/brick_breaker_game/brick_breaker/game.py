"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game components
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score: Score = Score()
        
        # Game state
        self.lives: int = 3
        self.game_over: bool = False
        self.game_won: bool = False
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set initial ball velocity
        self.ball.velocity_x = 4.0
        self.ball.velocity_y = -4.0

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles events, updates game state, and renders the game.
        """
        clock = pygame.time.Clock()
        
        while not self.game_over and not self.game_won:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.game_over = True
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update ball position
            self.ball.move()
            
            # Check for collisions
            self._handle_collisions()
            
            # Check game over conditions
            self._check_game_conditions()
            
            # Render everything
            self._render()
            
            # Control game speed
            clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball and brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.is_destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                bricks_to_remove.append(brick)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            brick.destroy()
        
        # Ball boundary collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Ball falls below paddle (lose life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.velocity_x = 4.0
            self.ball.velocity_y = -4.0

    def _check_game_conditions(self) -> None:
        """Check if the game has been won or lost."""
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed)
        if self.score.is_winner(destroyed_bricks, len(self.bricks)):
            self.game_won = True
        
        # Check lose condition
        if self.score.is_loser(self.lives):
            self.game_over = True

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill background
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
            if not brick.is_destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()