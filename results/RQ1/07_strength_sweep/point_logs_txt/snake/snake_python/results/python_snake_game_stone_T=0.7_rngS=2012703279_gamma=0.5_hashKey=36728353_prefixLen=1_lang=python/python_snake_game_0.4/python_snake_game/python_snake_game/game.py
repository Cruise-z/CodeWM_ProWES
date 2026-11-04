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
    
    This class manages the game state, handles user input, updates game objects,
    and renders the game display.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20) -> None:
        """
        Initialize the Game with screen and grid parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of each grid cell in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        
        # Initialize game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width,
                         screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width,
                                   screen_height=screen_height,
                                   grid_size=grid_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Initialize Pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's movement direction.
        Prevents 180-degree turns and ensures smooth control.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -self.grid_size))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, self.grid_size))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-self.grid_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((self.grid_size, 0))
                    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if self.collision.check_snake_boundary_collision(self.snake):
            self.running = False
            return
            
        if self.collision.check_snake_self_collision(self.snake):
            self.running = False
            return
            
        # Check if snake ate food
        if self.collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Generate new food
            self.food.generate_food()
            
            # Increase score
            self.score += 1
            
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score on the game display.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                            pygame.Rect(segment[0], segment[1],
                                      self.grid_size, self.grid_size))
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                        pygame.Rect(food_pos[0], food_pos[1],
                                  self.grid_size, self.grid_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes the game state and continues running until the game ends.
        Handles input, updates, and rendering in each iteration.
        """
        self.running = True
        
        while self.running:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render the game
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS