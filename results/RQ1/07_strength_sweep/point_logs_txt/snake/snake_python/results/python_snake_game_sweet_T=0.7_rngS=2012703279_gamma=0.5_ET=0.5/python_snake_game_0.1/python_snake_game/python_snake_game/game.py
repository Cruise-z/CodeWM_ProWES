"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game elements on the screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and segment size.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The width and height of each snake segment in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=screen_width // segment_size,
                        grid_height=screen_height // segment_size,
                        segment_size=segment_size)
        self.collision = Collision(screen_width=screen_width,
                                  screen_height=screen_height,
                                  segment_size=segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Initialize pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        This method processes keyboard events to change the snake's direction
        while preventing 180-degree turns.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -self.segment_size))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, self.segment_size))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-self.segment_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((self.segment_size, 0))
                    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food consumption, and collision detection.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for any collisions
        if self.collision.check_collision(self.snake, self.food):
            self.running = False
            
    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method clears the screen and draws the snake and food.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                           pygame.Rect(segment[0], segment[1],
                                     self.segment_size, self.segment_size))
        
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                       pygame.Rect(food_pos[0], food_pos[1],
                                 self.segment_size, self.segment_size))
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling input,
        updating game state, and rendering the display until the game ends.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Return game result
        return "lose"