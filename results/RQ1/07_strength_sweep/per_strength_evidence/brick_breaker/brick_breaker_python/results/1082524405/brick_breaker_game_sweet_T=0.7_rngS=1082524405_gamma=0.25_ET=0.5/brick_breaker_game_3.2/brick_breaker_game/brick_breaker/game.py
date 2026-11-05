"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_brick_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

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
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(
            screen_width // 2 - 40,
            screen_height - 50
        )
        self.bricks: List[Brick] = []
        self.score: Score = Score()
        
        # Game state
        self.running: bool = False
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set initial ball velocity
        self.ball.vx = 4.0
        self.ball.vy = -4.0

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_events(self) -> None:
        """Process game events like keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_ESCAPE:
                    self.running = False

    def _handle_input(self) -> None:
        """Handle player input for paddle movement."""
        keys = pygame.key.get_pressed()
        paddle_speed = 5
        
        if keys[pygame.K_LEFT]:
            self.paddle.move(-paddle_speed, 0)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(paddle_speed, 0)
            
        # Keep paddle within screen bounds
        paddle_bounds = self.paddle.get_bounds()
        if paddle_bounds[0] < 0:
            self.paddle.set_position(0, self.paddle.y)
        if paddle_bounds[2] > self.screen_width:
            self.paddle.set_position(
                self.screen_width - self.paddle.width,
                self.paddle.y
            )

    def _update_game_state(self) -> None:
        """Update all game objects and check for collisions."""
        # Move the ball
        self.ball.move()
        
        # Check collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Check collision with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.alive and check_brick_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                bricks_to_remove.append(brick)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check win condition
        if len([b for b in self.bricks if b.alive]) == 0:
            self.running = False

    def _draw_objects(self) -> None:
        """Draw all game objects on the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (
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
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game's execution flow, handling events,
        updating game state, and rendering graphics until the game ends.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_objects()
            
            # Control game speed
            clock.tick(60)
            
        # Clean up
        pygame.quit()