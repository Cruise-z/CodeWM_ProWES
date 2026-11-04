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
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score system
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.running = True
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def _handle_events(self) -> None:
        """Handle pygame events such as quitting and keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _handle_input(self) -> None:
        """Process keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        
        self.paddle.move(direction)

    def _update_game_state(self) -> None:
        """Update the positions and states of game objects."""
        # Move the ball
        self.ball.move()
        
        # Check collisions with walls
        if self.ball.x <= self.ball.radius or self.ball.x >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Check collisions with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                brick.destroy()
                bricks_to_remove.append(brick)
                self.ball.bounce(vertical=True)
                self.score.update(10)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
            
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if not b.exists]), len(self.bricks)):
            self.running = False
            
        # Check lose condition
        if self.lives <= 0:
            self.running = False

    def _draw_objects(self) -> None:
        """Render all game objects to the screen."""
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
            pygame.Rect(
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
                    pygame.Rect(
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop, processing events, updating
        game state, and rendering the game.
        """
        while self.running:
            self._handle_events()
            self._handle_input()
            self._update_game_state()
            self._draw_objects()
            self.clock.tick(60)  # 60 FPS
            
        # Quit Pygame when done
        pygame.quit()