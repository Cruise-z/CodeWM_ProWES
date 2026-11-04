"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's lifecycle, managing the main game loop,
handling user input, updating game state, and rendering the game elements.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, resolve_ball_brick_collision, resolve_ball_paddle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, handles user input, updates game state,
    and coordinates interactions between game entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game window
            screen_height: Height of the game window
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50,
            width=100,
            height=10,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score = Score()
        self.running = True
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        This method creates a grid of bricks at the top of the screen.
        """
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
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)

    def handle_input(self) -> None:
        """
        Handle user input for controlling the paddle.
        
        This method checks for keyboard events and moves the paddle accordingly.
        """
        keys = pygame.key.get_pressed()
        
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)

    def handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and other game entities
        and resolves them appropriately.
        """
        # Ball and wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            resolve_ball_paddle_collision(self.ball, self.paddle)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                resolve_ball_brick_collision(self.ball, brick)

    def update_score(self) -> None:
        """
        Update the score based on destroyed bricks.
        
        This method calculates the current score and updates the score tracker.
        """
        self.score.update(self.bricks)

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method updates positions, handles collisions, and manages game state.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self.handle_collisions()
        
        # Update score
        self.update_score()

    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method draws the ball, paddle, bricks, and score onto the screen.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (brick.x, brick.y, brick.width, brick.height)
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if the game is over, False otherwise
        """
        # Check win condition
        if self.score.is_game_won(len(self.bricks)):
            return True
            
        # Check lose condition (simplified - ball goes below paddle)
        if self.ball.y > self.screen_height:
            return True
            
        return False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handling input, updating state,
        rendering graphics, and managing the game lifecycle.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render()
            
            # Check if game is over
            if self.is_game_over():
                self.running = False
                
            # Control game speed
            self.clock.tick(60)
        
        # Quit Pygame
        pygame.quit()