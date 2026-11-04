"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, update, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        
        # Initialize game components
        self.ball = Ball((screen_width // 2, screen_height // 2), (4, -4))
        self.paddle = Paddle((screen_width // 2 - 50, screen_height - 50))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up bricks
        self._setup_bricks()
        
        # Game state
        self.running = False
        self.lives = 3
        self.bricks_destroyed = 0
        self.total_bricks = len(self.bricks)
        
    def _setup_bricks(self) -> None:
        """Set up the initial arrangement of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick((x, y), brick_width, brick_height, (255, 0, 0), 10)
                self.bricks.append(brick)

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result message of the game.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle user input
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            self.paddle.move(direction)
            self.paddle.set_bounds(0, self.screen_width)
            
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Control frame rate
            clock.tick(60)
            
        pygame.quit()
        return "Game ended"

    def update(self) -> None:
        """Update the game state."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
        
        # Check collision with paddle
        handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        for brick in self.bricks:
            if handle_ball_brick_collision(self.ball, brick):
                self.score.update(brick.points)
                self.bricks_destroyed += 1
                
        # Check win condition
        if self.score.is_win(self.bricks_destroyed, self.total_bricks):
            self.running = False
            print("You Win!")
            
        # Check loss condition
        if self.ball.get_rect().bottom >= self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
                print("Game Over!")

    def render(self) -> None:
        """Render the game elements."""
        if self.screen is None:
            return
            
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.position[0]), int(self.ball.position[1])),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.get_rect()
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.get_rect()
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        pygame.display.flip()