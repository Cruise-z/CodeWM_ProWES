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
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game state."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(
            screen_width // 2 - 50, 
            screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score: Score = Score()
        self.lives: int = 3
        self.running: bool = True
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create the initial arrangement of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Start position for the first brick
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_events(self) -> None:
        """Handle Pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_game_state(self) -> None:
        """Update the game state for the current frame."""
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.x <= 0 or self.ball.x >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle ball collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Handle ball collision with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.set_position(self.screen_width // 2, self.screen_height // 2)
            # Reset ball velocity
            self.ball.dx = 5.0
            self.ball.dy = -5.0
            
        # Move paddle with keyboard input
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Clamp paddle to screen bounds
        self.paddle.clamp_to_bounds(0, self.screen_width, 0, self.screen_height)
        
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if not b.exists]), len(self.bricks)):
            self.running = False
            
        # Check lose condition
        if self.lives <= 0:
            self.running = False

    def _draw_objects(self) -> None:
        """Draw all game objects to the screen."""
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
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.exists:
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
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game loop, handling events, updating game state,
        and rendering the game world.
        """
        while self.running:
            self._handle_events()
            self._update_game_state()
            self._draw_objects()
            self.clock.tick(60)  # 60 FPS
            
        # Clean up Pygame
        pygame.quit()