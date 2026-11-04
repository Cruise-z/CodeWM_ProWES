"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, initializes game entities,
    runs the main game loop, and handles game events.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.screen = None
        self.clock = None
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = self._create_bricks()
        self.score: Score = Score()
        
        # Game state
        self.running: bool = False
        self.ball_lives: int = 3

    def _create_bricks(self) -> List[Brick]:
        """
        Create a grid of bricks for the game.
        
        Returns:
            List of Brick objects arranged in a grid pattern
        """
        bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                bricks.append(Brick(x, y, brick_width, brick_height))
        
        return bricks

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes the pygame environment, handles events, updates game state,
        and renders the game screen.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move("left")
            if keys[pygame.K_RIGHT]:
                self.paddle.move("right")
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Cap the frame rate
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Check collisions with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check collisions with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if brick.alive and check_collision(self.ball, brick):
                brick.destroy()
                self.score.update(10)
                self.ball.bounce('vertical')
                break  # Only process one collision per frame
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.ball_lives -= 1
            if self.ball_lives > 0:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.dx = 3.0
                self.ball.dy = -3.0
            else:
                # Game over
                self.running = False
        
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.alive)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.running = False

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), 
                        (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height))
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(self.screen, (255, 0, 0), 
                               (brick.x, brick.y, brick.width, brick.height))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.ball_lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()