"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    score tracking, and the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.running: bool = False
        
        # Initialize game objects
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            dx=5,
            dy=-5
        )
        
        self.paddle: Paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50,
            width=100,
            height=10,
            speed=8
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score: Score = Score()
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create a grid of bricks for the game."""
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
                brick = Brick(x, y, brick_width, brick_height, points=10)
                self.bricks.append(brick)

    def handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update(self) -> None:
        """Update game state."""
        # Move the ball
        self.ball.move()
        
        # Handle ball-paddle collision
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle ball-brick collisions
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update(brick.points)
        
        # Check if ball is out of bounds (lose condition)
        if self.score.is_loss(self.ball.y, self.screen_height):
            self.running = False
            
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            self.running = False

    def draw(self) -> None:
        """Draw all game objects to the screen."""
        # Fill screen with black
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
            (0, 255, 0),
            self.paddle.get_rect()
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.get_rect()
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_points()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating game state, and rendering graphics until the game ends.
        """
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(60)  # 60 FPS