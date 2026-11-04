"""
Game orchestration module for the Snake Game.

This module implements the main game loop and coordinates between
the snake, food, and collision detection components.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game state, handles user input, updates game elements,
    and determines game outcomes.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, initial_snake_length: int = 3):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
            segment_size: The width and height of each snake segment.
            initial_snake_length: The initial length of the snake.
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game elements
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size,
            initial_length=initial_snake_length
        )
        self.food = Food(screen_width, screen_height, segment_size)
        
        # Game state
        self.running = True
        self.score = 0
        self.segment_size = segment_size
        
    def handle_input(self) -> None:
        """
        Handle user input events for controlling the snake.
        
        Processes keyboard input to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.get_head()
        
        # Check wall collision
        if Collision.check_wall_collision(
            snake_head, 
            self.screen_width, 
            self.screen_height, 
            self.segment_size
        ):
            self.running = False
            return
        
        # Check self collision
        if Collision.check_self_collision(self.snake.get_segments()):
            self.running = False
            return
        
        # Check food collision
        if Collision.check_food_collision(snake_head, self.food.get_position()):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 1
            
            # Generate new food
            self.food.generate_food()
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, (0, 255, 0), segment)
        
        # Draw the food
        pygame.draw.rect(self.screen, (255, 0, 0), self.food.get_position())
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Controls the flow of the game including input handling, updating, 
        rendering, and cleanup.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        while self.running:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render the game
            self.render()
            
            # Control the frame rate
            self.clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        # Return appropriate status
        if self.score == 0:
            return "game_over"
        else:
            return f"game_over_with_score_{self.score}"