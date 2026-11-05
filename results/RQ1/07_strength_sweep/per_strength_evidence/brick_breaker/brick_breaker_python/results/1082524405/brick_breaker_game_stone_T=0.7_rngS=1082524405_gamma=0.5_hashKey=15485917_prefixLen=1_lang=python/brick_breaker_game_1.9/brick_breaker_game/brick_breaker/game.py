"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class responsible for coordinating
the game's lifecycle, including initialization, updating game state,
and handling the main game loop.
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
    Main game class that orchestrates the brick breaker gameplay.
    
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
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        Creates a grid of red bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop, event processing,
        updating game state, and rendering the display.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self.update()
            
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(60)

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection,
        and game logic updates.
        """
        # Move the paddle
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        self._handle_wall_collisions()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
        
        # Check for collisions with bricks
        for brick in self.bricks[:]:  # Use slice copy to avoid modification during iteration
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                self.score.update()
                break  # Only handle one collision per frame
        
        # Check for win condition
        if self.score.is_win(len(self.bricks)):
            print("You Win!")
            self.running = False

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen boundaries (walls).
        
        This method checks if the ball hits the edges of the screen
        and responds appropriately.
        """
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Bottom wall (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            print("Game Over!")
            self.running = False

    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method draws all game entities and updates the display.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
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
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()