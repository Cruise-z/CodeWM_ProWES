"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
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
        self.ball = Ball((screen_width // 2, screen_height // 2), (4, -4))
        self.paddle = Paddle((screen_width // 2 - 40, screen_height - 30))
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up bricks
        self._setup_bricks()
        
        # Set paddle bounds
        self.paddle.set_bounds(0, screen_width)
        
        # Game state
        self.running = True
        self.won = False
        self.lost = False

    def _setup_bricks(self) -> None:
        """Set up the brick layout."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 30
        brick_offset_y = 60
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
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
        
        # Handle paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
        
        # Update paddle bounds
        self.paddle.set_bounds(0, self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        horizontal_bounce, vertical_bounce = handle_wall_collisions(
            self.ball.rect, 
            self.screen_width, 
            self.screen_height
        )
        
        if horizontal_bounce:
            self.ball.bounce(horizontal=True)
        if vertical_bounce:
            # Check if player lost
            if self.ball.rect.bottom >= self.screen_height:
                self.lost = True
                return False
            else:
                self.ball.bounce(vertical=True)
        
        # Check collision with paddle
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
        
        # Check collision with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed:
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.score.update(10)
                    self.ball.bounce(horizontal=True, vertical=True)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check win condition
        if len([b for b in self.bricks if not b.destroyed]) == 0:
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
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
        elif self.lost:
            lose_text = font.render("Game Over!", True, (255, 255, 255))
            text_rect = lose_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(lose_text, text_rect)
        
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game ("won" or "lost").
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