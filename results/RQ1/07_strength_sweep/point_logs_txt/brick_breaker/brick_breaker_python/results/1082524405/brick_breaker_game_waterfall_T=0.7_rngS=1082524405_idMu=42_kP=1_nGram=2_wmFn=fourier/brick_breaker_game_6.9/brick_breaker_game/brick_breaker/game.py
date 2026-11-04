"""Game lifecycle orchestration for the brick breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle including initialization, updating, and rendering."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Ball = None
        self.paddle: Paddle = None
        self.bricks: List[Brick] = []
        self.score: Score = None
        self.initialize_game()

    def initialize_game(self) -> None:
        """Initialize game components."""
        # Initialize ball
        self.ball = Ball(
            position=(self.screen_width // 2, self.screen_height // 2),
            velocity=(4, -4),
            radius=10
        )
        
        # Initialize paddle
        self.paddle = Paddle(
            position=(self.screen_width // 2 - 50, self.screen_height - 50),
            width=100,
            height=15,
            color=(255, 255, 255),
            speed=5
        )
        
        # Initialize bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(position=(x, y), width=brick_width, height=brick_height)
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score(initial_value=0)

    def update(self) -> bool:
        """Update game state.
        
        Returns:
            bool: True if the game should continue, False if game over.
        """
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.position[0] <= self.ball.radius or \
           self.ball.position[0] >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
            
        if self.ball.position[1] <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Handle ball collision with paddle
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
            
        # Handle ball collision with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if not brick.destroyed and handle_ball_brick_collision(self.ball.rect, brick.rect):
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check if ball went below the paddle (lose condition)
        if self.ball.position[1] > self.screen_height:
            # For simplicity, just end the game
            return False
            
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if b.destroyed]), len(self.bricks)):
            return False
            
        return True

    def run(self) -> str:
        """Run the main game loop.
        
        Returns:
            str: The result of the game run.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
                
            self.paddle.move(direction)
            self.paddle.set_bounds(0, self.screen_width - self.paddle.width)
            
            # Update game state
            running = self.update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Black background
            
            # Draw ball
            pygame.draw.circle(
                screen,
                self.ball.color,
                (int(self.ball.position[0]), int(self.ball.position[1])),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                self.paddle.color,
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()
        return "Game completed"