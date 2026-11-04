"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class which orchestrates the game's
lifecycle, including initialization, main game loop, and updating game state.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, ball_paddle_collision, ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 30)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 50
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score = Score()
        self.lives = 3
        self.max_lives = 3
        self.game_over = False
        self.won = False

    def _handle_input(self) -> None:
        """Handle user input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        
        self.paddle.move(direction)

    def _update_ball(self) -> None:
        """Update ball position and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Handle paddle collision
        if ball_paddle_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Handle brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed and ball_brick_collision(self.ball, brick):
                brick.destroy()
                bricks_to_remove.append(brick)
                self.ball.bounce(vertical=True)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.velocity_x = 3.0
                self.ball.velocity_y = -3.0

    def _check_win_condition(self) -> None:
        """Check if the player has won the game."""
        bricks_destroyed = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.won = True
            self.game_over = True

    def run(self) -> str:
        """
        Run the main game loop.

        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Initialize pygame
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        # Set initial ball velocity
        self.ball.velocity_x = 3.0
        self.ball.velocity_y = -3.0
        
        running = True
        while running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_ball()
            self._check_win_condition()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                (255, 255, 255),
                pygame.Rect(
                    int(self.paddle.x),
                    int(self.paddle.y),
                    self.paddle.width,
                    self.paddle.height
                )
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        screen,
                        (255, 0, 0),
                        pygame.Rect(
                            int(brick.x),
                            int(brick.y),
                            brick.width,
                            brick.height
                        )
                    )
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        # Clean up
        pygame.quit()
        
        # Return game result
        if self.won:
            return "win"
        else:
            return "lose"