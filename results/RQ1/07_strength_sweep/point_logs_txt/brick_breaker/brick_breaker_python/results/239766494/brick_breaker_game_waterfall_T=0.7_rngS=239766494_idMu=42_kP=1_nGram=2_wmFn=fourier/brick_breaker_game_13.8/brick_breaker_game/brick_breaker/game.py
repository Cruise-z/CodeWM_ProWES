"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game components
        self.ball = Ball((screen_width // 2, screen_height // 2), (5, -5))
        self.paddle = Paddle((screen_width // 2 - 40, screen_height - 30))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up bricks
        self._setup_bricks()
        
        # Game state
        self.running = True
        self.won = False
        self.lost = False
        
    def _setup_bricks(self) -> None:
        """Set up the bricks in the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick((x, y), brick_width, brick_height)
                self.bricks.append(brick)

    def update(self) -> bool:
        """Update the game state.
        
        Returns:
            True if the game should continue, False if it should stop.
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                return False
        
        # Get pressed keys
        keys = pygame.key.get_pressed()
        
        # Move paddle
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Set paddle bounds
        self.paddle.set_bounds(0, self.screen_width - self.paddle.width)
        
        # Move ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.position[0] <= self.ball.radius or self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Check if ball is out of bounds (lose condition)
        if self.ball.position[1] > self.screen_height:
            # Reset ball position
            self.ball = Ball((self.screen_width // 2, self.screen_height // 2), (5, -5))
            # For now we'll just end the game
            self.lost = True
            return False
        
        # Check paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Check brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed:
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.score.update(10)
                    self.ball.bounce(vertical=True)
                    bricks_to_remove.append(brick)
                    
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_winner(bricks_destroyed, len(self.bricks)):
            self.won = True
            return False
            
        return True

    def render(self) -> None:
        """Render the game state."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.position[0]), int(self.ball.position[1])),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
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
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose message
        if self.won:
            win_text = font.render("You Win!", True, (255, 255, 255))
            text_rect = win_text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
            self.screen.blit(win_text, text_rect)
        elif self.lost:
            lose_text = font.render("Game Over!", True, (255, 255, 255))
            text_rect = lose_text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
            self.screen.blit(lose_text, text_rect)
            
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run ("won" or "lost").
        """
        while self.running:
            self.running = self.update()
            self.render()
            self.clock.tick(60)  # 60 FPS
            
        if self.won:
            return "won"
        elif self.lost:
            return "lost"
        else:
            return "quit"