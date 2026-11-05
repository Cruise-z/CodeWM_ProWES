"""
Game lifecycle orchestration for the brick breaker game.

This module implements the Game class which coordinates the game's lifecycle,
managing the ball, paddle, bricks, and score while handling the main game loop.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the brick breaker game lifecycle and state management."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks
        self._create_bricks()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks at the top of the screen."""
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.

        This method initializes pygame, sets up the game window, and runs the
        primary game loop until the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within bounds
            self.paddle.clamp_to_bounds(self.screen_width)
            
            # Move ball
            self.ball.move()
            
            # Check for collisions
            # Ball with paddle
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Ball with bricks
            bricks_to_remove = []
            for brick in self.bricks:
                if brick.exists and check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    self.score.update(10)
                    bricks_to_remove.append(brick)
            
            # Remove destroyed bricks
            for brick in bricks_to_remove:
                if brick in self.bricks:
                    self.bricks.remove(brick)
            
            # Check win condition
            if self.score.is_win(len(self.bricks), len(self.bricks) - sum(1 for b in self.bricks if b.exists)):
                print("You Win!")
                running = False
            
            # Check loss condition
            if self.score.is_loss(self.ball.y, self.screen_height):
                print("Game Over!")
                running = False
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
            
            # Draw paddle
            paddle_rect = self.paddle.rect
            pygame.draw.rect(screen, (255, 255, 255), paddle_rect)
            
            # Draw bricks
            for brick in self.bricks:
                if brick.exists:
                    pygame.draw.rect(screen, (255, 0, 0), brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
        
        pygame.quit()