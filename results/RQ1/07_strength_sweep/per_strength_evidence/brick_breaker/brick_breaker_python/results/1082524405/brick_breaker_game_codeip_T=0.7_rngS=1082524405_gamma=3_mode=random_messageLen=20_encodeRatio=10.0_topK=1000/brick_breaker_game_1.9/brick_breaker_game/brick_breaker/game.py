"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, initializes all game entities,
    handles user input, updates game state, and renders the game screen.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height - 50,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 30,
            width=100,
            height=15,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y, brick_width, brick_height, (255, 0, 0))
                self.bricks.append(brick)
                
    def handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            self.paddle.move('left')
        if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            self.paddle.move('right')
            
        # Keep paddle within screen bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
    def update(self) -> None:
        """
        Update game state including ball position, collisions, and score.
        
        This method handles all game logic including:
        - Moving the ball
        - Checking for collisions
        - Updating score
        - Checking win/lose conditions
        """
        # Move the ball
        self.ball.move()
        
        # Check for wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
            
        # Check for paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
            
        # Check for brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to safely remove items
            if brick.is_active() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update()
                break  # Only handle one collision per frame
                
        # Check if ball is missed
        if self.ball.rect.bottom > self.screen_height:
            # In a real game, this would trigger a loss condition
            pass
            
        # Check win condition
        if self.score.is_win():
            # In a real game, this would trigger a win condition
            pass
            
    def render(self) -> None:
        """Render all game entities to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.get_position(),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if brick.is_active():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handling events, updating
        game state, and rendering the screen until the game is quit.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render the screen
            self.render()
            
            # Control game speed
            self.clock.tick(60)
            
        # Quit Pygame
        pygame.quit()