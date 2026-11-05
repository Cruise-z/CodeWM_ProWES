"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, initializing game components
and managing the flow of gameplay.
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
    
    This class manages the game state, coordinates between different game entities,
    and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50,
            width=100,
            height=15,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score(0)
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """
        Create a grid of bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick grid
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),   # Red
            (255, 165, 0), # Orange
            (255, 255, 0), # Yellow
            (0, 255, 0),   # Green
            (0, 0, 255)    # Blue
        ]
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                color = colors[row % len(colors)]
                brick = Brick(x, y, brick_width, brick_height, color, 10)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, game state updates,
        and rendering until the game is quit.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)

    def _update(self) -> None:
        """
        Update game state including ball movement and collision detection.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        self._check_wall_collisions()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                destroyed = handle_ball_brick_collision(self.ball, brick)
                if destroyed:
                    self.score.update(self.bricks)
        
        # Check if game is won
        if self.score.is_game_won(self.bricks):
            print("Congratulations! You won!")
            self.running = False

    def _check_wall_collisions(self) -> None:
        """
        Handle ball collisions with screen walls.
        """
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Bottom wall collision (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            print("Game Over! Ball fell below paddle.")
            self.running = False

    def _render(self) -> None:
        """
        Render all game objects to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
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