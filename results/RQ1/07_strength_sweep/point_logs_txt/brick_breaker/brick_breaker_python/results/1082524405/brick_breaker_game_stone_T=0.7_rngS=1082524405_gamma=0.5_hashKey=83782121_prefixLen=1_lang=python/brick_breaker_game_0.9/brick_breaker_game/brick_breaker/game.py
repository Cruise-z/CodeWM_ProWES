"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class that coordinates the game's
lifecycle, including initialization, main game loop, and event handling.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score. It handles the main game loop and event processing.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game window. Defaults to 800.
            screen_height (int): Height of the game window. Defaults to 600.
        """
        # Initialize Pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle: Paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = 8
        rows = 10
        
        for row in range(rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x=x, y=y))
        
        # Initialize score
        self.score: Score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop, event processing, updating game state,
        and rendering the game screen.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(60)
            
        pygame.quit()

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the ball, checking collisions, and updating the score.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self.handle_collisions()
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.score.update(lives_lost=1)
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.velocity_x = 5.0
            self.ball.velocity_y = -5.0
            
        # Check win/lose conditions
        if self.score.is_game_over():
            print("Game Over!")
            self.running = False
        elif self.score.is_win():
            print("You Win!")
            self.running = False

    def handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This method checks for collisions between the ball and various game objects
        and responds appropriately.
        """
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            bounce_direction = handle_ball_collision(self.ball, self.paddle)
            self.ball.bounce(bounce_direction)
            
        # Ball and brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                # Handle brick destruction
                if brick.destroy():
                    bricks_to_remove.append(brick)
                    # Update score
                    self.score.update(bricks_destroyed=1)
                    
                # Handle ball bounce
                bounce_direction = handle_ball_collision(self.ball, brick)
                self.ball.bounce(bounce_direction)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)

    def render(self) -> None:
        """
        Render the game screen.
        
        This method clears the screen and draws all game objects.
        """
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
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw bricks
        for brick in self.bricks:
            pygame.draw.rect(
                self.screen,
                (255, 0, 0),
                (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
            )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()