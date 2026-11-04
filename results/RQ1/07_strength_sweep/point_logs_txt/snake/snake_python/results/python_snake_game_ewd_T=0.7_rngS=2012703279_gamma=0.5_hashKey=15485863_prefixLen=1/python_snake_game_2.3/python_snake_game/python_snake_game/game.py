"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and execution flow.
    
    This class orchestrates the game components, handles user input,
    updates game state, and renders the game screen.
    """
    
    def __init__(self, width: int = 800, height: int = 600, segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and segment size.
        
        Args:
            width: The width of the game window in pixels
            height: The height of the game window in pixels
            segment_size: The size of each snake and food segment in pixels
        """
        self.width = width
        self.height = height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on window size
        self.grid_width = width // segment_size
        self.grid_height = height // segment_size
        
        # Initialize game components
        self.snake = Snake((segment_size, segment_size), segment_size)
        self.food = Food(self.grid_width, self.grid_height, segment_size)
        self.collision = Collision()
        
        # Game state
        self.running = False
        self.score = 0
        
    def handle_input(self) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Processes pygame events to detect key presses and update snake direction.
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
        
        # Check for food collision
        if self.collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(self.snake, (self.width, self.height)):
            self.running = False
            
        # Check for self collision
        if self.collision.check_self_collision(self.snake):
            self.running = False
            
    def render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw the food
        pygame.draw.rect(
            screen,
            (255, 0, 0),
            self.food.get_rect()
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame display, handles input, updates game state,
        and renders the game until the game ends.
        """
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        screen = pygame.display.set_mode((self.width, self.height))
        clock = pygame.time.Clock()
        
        # Set game running flag
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            clock.tick(10)  # 10 FPS