"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop and coordinates all game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, resolve_ball_brick_collision, resolve_ball_paddle_collision
from .score import Score


class Game:
    """Manages the overall game lifecycle and coordination of game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game window
            screen_height: Height of the game window
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.running = True
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        Handles events, updates game state, and renders the game.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(60)

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        Moves the ball, checks collisions, and updates score.
        """
        # Move the ball
        self.ball.move()
        
        # Check collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            resolve_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                resolve_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                break
        
        # Check if ball fell below paddle (lose condition)
        if self.ball.y > self.screen_height:
            self.running = False

    def render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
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
            pygame.Rect(
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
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
        
        # Update display
        pygame.display.flip()