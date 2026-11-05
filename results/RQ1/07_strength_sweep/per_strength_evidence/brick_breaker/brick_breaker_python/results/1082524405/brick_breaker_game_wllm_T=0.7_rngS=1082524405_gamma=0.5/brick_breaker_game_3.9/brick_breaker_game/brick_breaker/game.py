"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, and updating game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    ball_paddle_collision,
    ball_brick_collision,
    wall_collision
)
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and interactions."""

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
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(
            screen_width / 2 - 50,
            screen_height - 30,
            100,
            10,
            8
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        self.score.set_max_points(len(self.bricks) * 10)
        
        # Game state
        self.lives = 3
        self.running = True

    def _create_bricks(self) -> None:
        """Create the initial arrangement of bricks."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 50
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.

        Initializes pygame, handles events, updates game state,
        and manages rendering.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        pygame.display.set_caption("Brick Breaker")
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle keyboard input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self._update()
            
            # Render
            screen.fill((0, 0, 0))  # Clear screen with black
            self._render(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()

    def _update(self) -> None:
        """Update all game entities and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        left_collision, right_collision, top_collision = wall_collision(
            self.ball, self.screen_width, self.screen_height
        )
        
        # Handle wall bounces
        if left_collision or right_collision:
            self.ball.bounce('horizontal')
        if top_collision:
            self.ball.bounce('vertical')
            
        # Check if ball hits bottom (lose a life)
        if self.ball.rect.bottom >= self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.screen_width / 2
                self.ball.y = self.screen_height / 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = -5.0
                
        # Check paddle collision
        if ball_paddle_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
            
        # Check brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if not brick.destroyed and ball_brick_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                
                # Check win condition
                if self.score.is_win():
                    self.running = False

    def _render(self, screen: pygame.Surface) -> None:
        """Render all game entities on the screen."""
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        screen.blit(lives_text, (self.screen_width - 120, 10))