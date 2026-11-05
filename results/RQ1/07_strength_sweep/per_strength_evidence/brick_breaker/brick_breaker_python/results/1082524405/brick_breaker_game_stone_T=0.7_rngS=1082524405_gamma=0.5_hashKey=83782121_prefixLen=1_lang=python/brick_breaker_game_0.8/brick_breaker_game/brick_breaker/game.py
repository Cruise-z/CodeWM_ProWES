"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, and handling of game events such as collisions and scoring.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, check_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    score, and game loop execution.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen. Defaults to 800.0.
            screen_height (float): Height of the game screen. Defaults to 600.0.
        """
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=10.0,
            velocity_x=5.0,
            velocity_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width / 2,
            y=screen_height - 50,
            width=100.0,
            height=15.0,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score(initial_score=0)
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> None:
        """
        Create a grid of bricks at the top of the screen.
        """
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Start position for the first brick
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
    
    def handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        """
        # Check wall collisions
        wall_collisions = check_wall_collision(
            self.ball, self.screen_width, self.screen_height
        )
        
        if wall_collisions['horizontal']:
            self.ball.bounce('horizontal')
            
        if wall_collisions['vertical']:
            self.ball.bounce('vertical')
        
        # Check paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
    
    def update_score(self) -> None:
        """
        Update the score based on game events.
        """
        # Score is updated during collision handling
        pass
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, sets up the game window,
        and runs the main game loop until the game ends.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((int(self.screen_width), int(self.screen_height)))
        pygame.display.set_caption("Brick Breaker")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Set game running flag
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle paddle movement (keyboard input)
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.ball.move()
            self.handle_collisions()
            
            # Check win/lose conditions
            if self.score.is_win(self.bricks):
                print("You Win!")
                self.running = False
            elif self.score.is_loss(self.ball.y, self.screen_height):
                print("Game Over!")
                self.running = False
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                int(self.ball.radius)
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                (255, 255, 255),
                (
                    int(self.paddle.x - self.paddle.width / 2),
                    int(self.paddle.y - self.paddle.height / 2),
                    int(self.paddle.width),
                    int(self.paddle.height)
                )
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        screen,
                        (255, 0, 0),
                        (
                            int(brick.x),
                            int(brick.y),
                            int(brick.width),
                            int(brick.height)
                        )
                    )
            
            # Update display
            pygame.display.flip()
            
            # Control frame rate
            clock.tick(60)
        
        # Clean up
        pygame.quit()