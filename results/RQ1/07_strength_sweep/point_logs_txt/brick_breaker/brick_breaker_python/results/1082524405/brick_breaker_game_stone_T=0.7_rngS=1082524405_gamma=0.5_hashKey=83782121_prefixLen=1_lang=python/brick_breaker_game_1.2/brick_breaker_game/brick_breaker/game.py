"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, resolve_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """
    
    def __init__(self, width: int = 800, height: int = 600):
        """
        Initialize the game with default dimensions.
        
        Args:
            width: Width of the game window
            height: Height of the game window
        """
        self.width = width
        self.height = height
        
        # Initialize game entities
        self.ball = Ball(x=width // 2, y=height // 2, radius=10)
        self.paddle = Paddle(
            x=width // 2 - 50,
            y=height - 50,
            width=100,
            height=10,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create the brick layout for the game."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        start_x = (self.width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Assign different point values to rows
                points = (rows - row) * 10
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        Checks for collisions between the ball and other game entities,
        then resolves them appropriately.
        """
        # Check collision with walls
        if self.ball.x <= self.ball.radius or self.ball.x >= self.width - self.ball.radius:
            self.ball.bounce('horizontal')
        if self.ball.y <= self.ball.radius:
            self.ball.bounce('vertical')
            
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            resolve_ball_collision(self.ball, self.paddle)
            
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                resolve_ball_collision(self.ball, brick)
                break  # Only handle one collision per frame for simplicity

    def update_score(self) -> None:
        """
        Update the score based on destroyed bricks.
        
        This method calculates and updates the current score.
        """
        self.score.update(self.bricks)

    def is_game_over(self) -> bool:
        """
        Check if the game is over (won or lost).
        
        Returns:
            bool: True if the game is over, False otherwise
        """
        return self.score.is_game_won(self.bricks) or self.score.is_game_lost()

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, runs the game loop until completion,
        and handles game state transitions.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.width, self.height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running and not self.is_game_over():
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.width)
                
            # Update game state
            self.ball.move()
            self.handle_collisions()
            self.update_score()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), int(self.ball.radius))
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), 
                           (int(self.paddle.x), int(self.paddle.y), 
                            int(self.paddle.width), int(self.paddle.height)))
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, (255, 0, 0), 
                                   (int(brick.x), int(brick.y), 
                                    int(brick.width), int(brick.height)))
            
            # Display score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()