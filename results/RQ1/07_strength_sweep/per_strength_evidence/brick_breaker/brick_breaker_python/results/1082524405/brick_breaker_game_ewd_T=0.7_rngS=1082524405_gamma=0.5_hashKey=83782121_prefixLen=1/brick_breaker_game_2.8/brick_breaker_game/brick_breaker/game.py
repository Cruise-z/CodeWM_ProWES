"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's lifecycle, managing the main game loop,
handling events, updating game state, and rendering the game elements.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, resolve_collision
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default is 800.0)
            screen_height: Height of the game screen (default is 600.0)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((int(screen_width), int(screen_height)))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=10.0
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 50,
            y=screen_height - 50,
            width=100.0,
            height=10.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_top = 60
        brick_offset_left = 30
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                brick_x = brick_offset_left + col * (brick_width + brick_padding)
                brick_y = brick_offset_top + row * (brick_height + brick_padding)
                self.bricks.append(Brick(brick_x, brick_y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.running = False
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution flow including:
        - Event processing
        - Game state updates
        - Rendering
        - Game termination conditions
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes:
        - Moving the ball
        - Checking for collisions
        - Updating scores
        - Handling game over conditions
        """
        # Move the ball
        self.ball.move()
        
        # Check collisions with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            resolve_collision(self.ball, self.paddle)
        
        # Check collisions with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal during iteration
            if not brick.destroyed and check_collision(self.ball, brick):
                resolve_collision(self.ball, brick)
                brick.destroy()
                self.score.increment_bricks_destroyed()
                self.score.update()
                break  # Only process one collision per frame for simplicity
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.screen_width / 2
                self.ball.y = self.screen_height / 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0
        
        # Check win condition
        if self.score.is_game_won(len(self.bricks)):
            self.running = False

    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        This includes clearing the screen, drawing game objects,
        and updating the display.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            pygame.Rect(
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    pygame.Rect(
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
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