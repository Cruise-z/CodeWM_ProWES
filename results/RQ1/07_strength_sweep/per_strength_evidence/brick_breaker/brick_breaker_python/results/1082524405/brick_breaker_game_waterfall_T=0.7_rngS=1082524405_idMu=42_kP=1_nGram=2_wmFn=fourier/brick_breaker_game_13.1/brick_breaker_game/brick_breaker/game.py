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
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        self.ball = Ball(
            position=(screen_width // 2, screen_height // 2),
            velocity=(4, -4),
            radius=10
        )
        
        self.paddle = Paddle(
            position=(screen_width // 2 - 50, screen_height - 50),
            width=100,
            height=20
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = True
        self.won = False
        self.lost = False

    def _create_bricks(self) -> None:
        """Create the brick layout."""
        brick_width = 80
        brick_height = 30
        brick_padding = 10
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(
                    position=(x, y),
                    width=brick_width,
                    height=brick_height
                )
                self.bricks.append(brick)

    def update(self) -> bool:
        """Update the game state.
        
        Returns:
            True if the game should continue, False if game over.
        """
        # Handle events
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                return False
        
        if self.won or self.lost:
            return False
        
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
        
        # Ensure paddle stays within screen bounds
        self.paddle.set_bounds(0, self.screen_width)
        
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
        
        # Check win condition
        if self.score.is_winner(self.bricks):
            self.won = True
            self.running = False
        
        # Check lose condition
        if self.score.is_loser(self.ball, self.screen_height):
            self.lost = True
            self.running = False
        
        return True

    def render(self) -> None:
        """Render the current game state."""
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
        
        # Draw win/lose message
        if self.won:
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
            self.screen.blit(win_text, text_rect)
        elif self.lost:
            lose_text = font.render("Game Over!", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.screen_width // 2, self.screen_height // 2))
            self.screen.blit(lose_text, text_rect)
        
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            A string describing the result of the game.
        """
        while self.running:
            self.update()
            self.render()
            self.clock.tick(60)  # 60 FPS
        
        if self.won:
            return "Congratulations! You won!"
        elif self.lost:
            return "Game Over! Better luck next time."
        else:
            return "Game interrupted."