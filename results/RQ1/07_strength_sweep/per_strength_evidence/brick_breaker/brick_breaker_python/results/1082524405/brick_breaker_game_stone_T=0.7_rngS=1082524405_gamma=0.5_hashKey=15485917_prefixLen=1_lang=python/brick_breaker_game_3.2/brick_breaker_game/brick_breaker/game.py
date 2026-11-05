"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score while handling game events,
updates, and rendering.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker gameplay."""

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
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
        # Initialize bricks in a grid pattern
        self.bricks: List[Brick] = []
        self._initialize_bricks()
        
        # Game score
        self.score: Score = Score()
        
        # Colors
        self.bg_color = (0, 0, 0)
        self.ball_color = (255, 255, 255)
        self.paddle_color = (255, 255, 255)
        self.brick_color = (255, 0, 0)

    def _initialize_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = offset_x + col * (brick_width + brick_padding)
                y = offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def handle_events(self) -> None:
        """Handle pygame events such as quitting and keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update(self) -> None:
        """
        Update game state including positions, collisions, and score.
        """
        if not self.running:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle with keyboard input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
        
        # Keep paddle within screen bounds
        if self.paddle.x < 0:
            self.paddle.x = 0
        if self.paddle.x + self.paddle.width > self.screen_width:
            self.paddle.x = self.screen_width - self.paddle.width
            
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only handle the first collision to prevent multiple brick destructions
                
        # Check win condition
        if self.score.check_win(self.bricks):
            self.running = False
            
        # Check loss condition (ball falls below paddle)
        if self.ball.y > self.screen_height:
            self.running = False
            
        # Update score
        self.score.update(self.bricks)

    def render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill background
        self.screen.fill(self.bg_color)
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        """
        self.running = True
        
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(60)  # 60 FPS
            
        pygame.quit()