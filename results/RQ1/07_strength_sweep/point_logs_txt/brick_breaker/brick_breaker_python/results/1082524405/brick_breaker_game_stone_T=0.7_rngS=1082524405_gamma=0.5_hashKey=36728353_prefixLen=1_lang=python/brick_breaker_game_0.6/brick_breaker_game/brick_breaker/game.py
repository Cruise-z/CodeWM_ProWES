"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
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
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, initializes components, and runs
    the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        # Initialize Pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game components
        self.ball: Ball = self._initialize_ball()
        self.paddle: Paddle = self._initialize_paddle()
        self.bricks: List[Brick] = self._initialize_bricks()
        self.score: Score = Score()
        
        # Game state
        self.running = False
        
    def _initialize_ball(self) -> Ball:
        """
        Initialize the ball at the center of the screen.
        
        Returns:
            Ball: Initialized ball object.
        """
        return Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
    def _initialize_paddle(self) -> Paddle:
        """
        Initialize the paddle at the bottom center of the screen.
        
        Returns:
            Paddle: Initialized paddle object.
        """
        return Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 50
        )
        
    def _initialize_bricks(self) -> List[Brick]:
        """
        Initialize a grid of bricks at the top of the screen.
        
        Returns:
            List[Brick]: List of initialized brick objects.
        """
        bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Start position for the brick grid
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (
                    255 if row % 3 == 0 else 0,
                    255 if row % 3 == 1 else 0,
                    255 if row % 3 == 2 else 0
                )
                bricks.append(Brick(x, y, brick_width, brick_height, color))
                
        return bricks
        
    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Result message when the game ends.
        """
        self.running = True
        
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
                
            # Keep paddle within screen bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_game_won(self.bricks):
                self.running = False
                return "Congratulations! You won!"
                
            # Check lose condition
            if self.score.is_game_lost(self.ball.y, self.screen_height):
                self.running = False
                return "Game Over! You lost."
                
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()
        return "Game completed successfully"
        
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        """
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()