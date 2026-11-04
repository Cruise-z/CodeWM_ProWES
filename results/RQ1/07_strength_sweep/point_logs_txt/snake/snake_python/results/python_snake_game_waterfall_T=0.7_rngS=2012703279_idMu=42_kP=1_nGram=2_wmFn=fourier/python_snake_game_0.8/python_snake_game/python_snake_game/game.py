"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game components.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, processes user input,
    updates game objects, and handles game events.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 segment_size: int = 20,
                 initial_snake_position: Tuple[int, int] = (400, 300)) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
            initial_snake_position: Initial position of the snake head
        """
        # Game constants
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Create game objects
        self.snake = Snake(initial_snake_position, segment_size)
        self.food = Food(
            grid_width=screen_width // segment_size,
            grid_height=screen_height // segment_size,
            segment_size=segment_size
        )
        
        # Game state
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard input to change snake direction.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Check for direction changes
        for key, direction in direction_map.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break  # Only process the first pressed direction
                
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get snake head position
        head_position = self.snake.get_head_position()
        
        # Check wall collision
        if Collision.check_wall_collision(
            head_position, 
            self.screen_width, 
            self.screen_height, 
            self.segment_size
        ):
            self.game_over = True
            return
            
        # Check self collision
        if Collision.check_self_collision(self.snake.get_all_segments()):
            self.game_over = True
            return
            
        # Check food collision
        if Collision.check_food_collision(
            head_position,
            self.food.get_position(),
            self.segment_size
        ):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
            
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes the game window and manages the game execution cycle.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                        
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw snake
            for segment in self.snake.get_all_segments():
                pygame.draw.rect(
                    screen,
                    (0, 255, 0),  # Green color
                    pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
                )
                
            # Draw food
            food_pos = self.food.get_position()
            pygame.draw.rect(
                screen,
                (255, 0, 0),  # Red color
                pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
            )
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
            # Check if game is over
            if self.game_over:
                # Display game over message (simple text)
                font = pygame.font.Font(None, 36)
                text = font.render("Game Over! Press ESC to quit.", True, (255, 255, 255))
                text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
                screen.blit(text, text_rect)
                pygame.display.flip()
                
                # Wait for escape key press to exit
                waiting = True
                while waiting:
                    for event in pygame.event.get():
                        if event.type == pygame.QUIT:
                            waiting = False
                            running = False
                        elif event.type == pygame.KEYDOWN:
                            if event.key == pygame.K_ESCAPE:
                                waiting = False
                                running = False
                
        return "game_over"