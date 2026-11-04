"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, handles user input, updates
    game objects, and renders the game screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            grid_width: The number of columns in the game grid
            grid_height: The number of rows in the game grid
        """
        # Game constants
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = 20
        
        # Game state
        self.screen = None
        self.clock = None
        self.running = False
        
        # Game objects
        self.snake = None
        self.food = None
        
        # Initialize game objects
        self._initialize_game_objects()
    
    def _initialize_game_objects(self) -> None:
        """Initialize the game objects (snake and food)."""
        # Create snake at center of screen
        start_x = self.screen_width // 2
        start_y = self.screen_height // 2
        self.snake = Snake((start_x, start_y), self.segment_size)
        
        # Create food
        self.food = Food((self.grid_width, self.grid_height), self.segment_size)
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the Pygame environment, sets up the game
        window, and runs the main game loop until the game is exited.
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock
        self.clock = pygame.time.Clock()
        
        # Set running flag
        self.running = True
        
        # Main game loop
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
    
    def _handle_events(self) -> None:
        """
        Handle Pygame events including user input.
        
        Processes keyboard input to change snake direction and handles
        window closing events.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key input to change snake direction
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state.
        
        This method updates the snake's position, checks for collisions,
        and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        boundaries = (self.screen_width, self.screen_height)
        
        # Check boundary collision
        if Collision.check_snake_boundary_collision(self.snake, boundaries):
            self.running = False
            
        # Check self collision
        if Collision.check_snake_self_collision(self.snake):
            self.running = False
            
        # Check food collision
        if Collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Generate new food
            self.food.generate_food()
    
    def _render(self) -> None:
        """
        Render the game screen.
        
        Draws the snake, food, and other game elements on the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw food
        pygame.draw.rect(self.screen, (255, 0, 0), self.food.get_rect())
        
        # Draw snake
        for segment in self.snake.segments:
            rect = pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            pygame.draw.rect(self.screen, (0, 255, 0), rect)
        
        # Update the display
        pygame.display.flip()