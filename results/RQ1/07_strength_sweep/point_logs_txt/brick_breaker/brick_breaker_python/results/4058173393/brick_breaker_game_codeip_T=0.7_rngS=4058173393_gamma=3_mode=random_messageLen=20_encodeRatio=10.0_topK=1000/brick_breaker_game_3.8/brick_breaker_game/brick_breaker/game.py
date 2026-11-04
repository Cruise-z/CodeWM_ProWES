"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_brick_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_boundary_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Ball = None
        self.paddle: Paddle = None
        self.bricks: List[Brick] = []
        self.score: Score = None
        self.lives: int = 3
        self.running: bool = False
        self.bricks_destroyed: int = 0
        self.total_bricks: int = 0

    def _initialize_game_objects(self) -> None:
        """Initialize all game objects."""
        # Initialize ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
            radius=10,
            speed_x=5,
            speed_y=-5
        )

        # Initialize paddle
        self.paddle = Paddle(
            x=self.screen_width // 2 - 40,
            y=self.screen_height - 20,
            width=80,
            height=10,
            speed=8
        )

        # Initialize bricks
        self.bricks.clear()
        self.bricks_destroyed = 0
        self.total_bricks = 0
        
        # Create a grid of bricks
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                if row % 2 == 0:
                    brick = Brick(x, y, brick_width, brick_height, 1)
                    brick.set_color((255, 0, 0))  # Red
                else:
                    brick = Brick(x, y, brick_width, brick_height, 1)
                    brick.set_color((0, 255, 0))  # Green
                    
                self.bricks.append(brick)
                self.total_bricks += 1

        # Initialize score
        self.score = Score()

    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
            
        self.paddle.move(direction)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Handle boundary collisions
        handle_boundary_collision(self.ball, self.screen_width, self.screen_height)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Check collisions with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_brick_collision(self.ball, brick):
                if handle_ball_brick_collision(self.ball, brick):
                    self.score.update(10)
                    self.bricks_destroyed += 1
                # Remove destroyed brick from list
                if brick.is_destroyed():
                    self.bricks.remove(brick)

    def _check_game_over_conditions(self) -> bool:
        """Check if the game should end (win or lose).

        Returns:
            True if game is over, False otherwise
        """
        # Check win condition
        if self.score.is_win(self.bricks_destroyed, self.total_bricks):
            return True
            
        # Check loss condition (ball falls below paddle)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                return True
                
        return False

    def _reset_ball_position(self) -> None:
        """Reset the ball to starting position."""
        self.ball.x = self.screen_width // 2
        self.ball.y = self.screen_height - 50
        self.ball.speed_x = 5
        self.ball.speed_y = -5
        self.ball.rect.x = self.ball.x - self.ball.radius
        self.ball.rect.y = self.ball.y - self.ball.radius

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            str: A message indicating the game result.
        """
        # Initialize pygame
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        # Initialize game objects
        self._initialize_game_objects()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Check game over conditions
            if self._check_game_over_conditions():
                if self.score.is_win(self.bricks_destroyed, self.total_bricks):
                    return "Congratulations! You won!"
                else:
                    return f"Game Over! Final Score: {self.score.value}"
                    
            # Reset ball position if needed
            if self.ball.y > self.screen_height:
                self._reset_ball_position()
                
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
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(
                        screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score and lives
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()
        return "Game finished"