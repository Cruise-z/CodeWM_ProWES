"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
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
    
    This class manages the game loop, initializes game entities,
    handles user input, updates game state, and renders the game.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle: Paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50
        )
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y))
        
        # Game state
        self.score: Score = Score()
        self.running: bool = True
        self.clock: pygame.time.Clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, game state updates,
        collision detection, rendering, and game end conditions.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.ball.move()
            
            # Check collisions
            self._check_collisions()
            
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                print("Congratulations! You won!")
                self.running = False
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit Pygame
        pygame.quit()

    def _check_collisions(self) -> None:
        """
        Check for collisions between game entities and handle responses.
        
        This method checks collisions between the ball and other entities
        and calls appropriate handlers.
        """
        # Ball and paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
        
        # Ball and wall collisions (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Ball and ceiling collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Ball falls below paddle (game over)
        if self.ball.y - self.ball.radius > self.screen_height:
            print("Game Over!")
            self.running = False

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method clears the screen and draws all visible game entities.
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
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()