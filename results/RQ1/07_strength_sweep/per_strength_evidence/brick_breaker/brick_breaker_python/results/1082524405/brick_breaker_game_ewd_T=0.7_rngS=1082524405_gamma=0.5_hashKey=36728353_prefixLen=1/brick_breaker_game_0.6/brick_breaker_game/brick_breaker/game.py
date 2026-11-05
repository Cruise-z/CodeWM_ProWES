"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_paddle_collision,
    handle_ball_brick_collision,
    handle_ball_paddle_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, coordinates interactions between
    game entities, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with screen dimensions and create game components.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        # Game entities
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
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        This method generates a grid of bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution flow, including event processing,
        updating game state, and rendering the game elements.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle ball collisions
            self._handle_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win/lose conditions
            if self.score.is_win(len(self.bricks)):
                print("You Win!")
                self.running = False
            elif self.score.is_loss(self.bricks, self.ball.y, self.screen_height):
                print("Game Over!")
                self.running = False
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self.clock.tick(60)

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses in the game.
        
        This method checks for collisions between the ball and bricks,
        as well as the ball and paddle, and responds appropriately.
        """
        # Check ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                handle_ball_brick_collision(self.ball, brick)
                break  # Only handle one collision per frame to avoid issues
        
        # Check ball-paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle wall collisions
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Bottom wall (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.ball.bounce(vertical=True)

    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method clears the screen and redraws all game entities.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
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
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()